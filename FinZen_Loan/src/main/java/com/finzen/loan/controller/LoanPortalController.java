package com.finzen.loan.controller;

import com.finzen.loan.model.*;
import com.finzen.loan.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@Controller
public class LoanPortalController {

    private final LoanService loanService;
    private final EmiCalculatorService emiCalculator;

    public LoanPortalController(LoanService loanService, EmiCalculatorService emiCalculator) {
        this.loanService = loanService;
        this.emiCalculator = emiCalculator;
    }

    private UserAccount currentUser(HttpSession session) {
        return (UserAccount) session.getAttribute("loggedInUser");
    }

    @GetMapping("/")
    public String home(@RequestParam(required = false) String category,
                       @RequestParam(defaultValue = "250000") double calcAmount,
                       @RequestParam(defaultValue = "10.5") double calcRate,
                       @RequestParam(defaultValue = "24") int calcTenure,
                       Model model, HttpSession session) {
        model.addAttribute("schemes", loanService.getAllSchemes(category));
        model.addAttribute("selectedCategory", category != null ? category : "ALL");
        model.addAttribute("calcAmount", calcAmount);
        model.addAttribute("calcRate", calcRate);
        model.addAttribute("calcTenure", calcTenure);
        model.addAttribute("emiPreview", emiCalculator.calculateEmiBreakdown(calcAmount, calcRate, calcTenure, 1.25));
        model.addAttribute("user", currentUser(session));
        return "index";
    }

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (currentUser(session) != null) {
            return "redirect:/dashboard";
        }
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String email,
                          @RequestParam String password,
                          HttpSession session,
                          RedirectAttributes ra) {
        UserAccount user = loanService.authenticate(email, password);
        if (user == null) {
            ra.addFlashAttribute("errorMsg", "Invalid email or password.");
            return "redirect:/login";
        }
        session.setAttribute("loggedInUser", user);
        ra.addFlashAttribute("successMsg", "Welcome back, " + user.getFullName() + "!");
        if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            return "redirect:/admin/loans";
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("userForm", new UserAccount());
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@ModelAttribute("userForm") UserAccount userForm,
                             HttpSession session,
                             RedirectAttributes ra) {
        try {
            UserAccount saved = loanService.registerCustomer(userForm);
            session.setAttribute("loggedInUser", saved);
            ra.addFlashAttribute("successMsg", "Account created! Your pre-qualified EMI profile is ready.");
            return "redirect:/dashboard";
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", e.getMessage());
            return "redirect:/register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes ra) {
        session.invalidate();
        ra.addFlashAttribute("successMsg", "You have been logged out.");
        return "redirect:/";
    }

    @GetMapping("/eligibility")
    public String eligibilityPage(Model model, HttpSession session) {
        UserAccount user = currentUser(session);
        double income = (user != null) ? user.getMonthlyIncome() : 50000;
        int cibil = (user != null) ? user.getCibilScore() : 750;
        double amount = 300000;

        model.addAttribute("user", user);
        model.addAttribute("income", income);
        model.addAttribute("cibil", cibil);
        model.addAttribute("amount", amount);
        model.addAttribute("eligibility", loanService.evaluateEligibility(income, cibil, amount));
        return "eligibility";
    }

    @PostMapping("/eligibility/check")
    public String checkEligibility(@RequestParam double monthlyIncome,
                                  @RequestParam int cibilScore,
                                  @RequestParam double requestedAmount,
                                  Model model, HttpSession session) {
        model.addAttribute("user", currentUser(session));
        model.addAttribute("income", monthlyIncome);
        model.addAttribute("cibil", cibilScore);
        model.addAttribute("amount", requestedAmount);
        model.addAttribute("eligibility", loanService.evaluateEligibility(monthlyIncome, cibilScore, requestedAmount));
        return "eligibility";
    }

    @GetMapping("/apply")
    public String applyPage(@RequestParam(required = false) Long schemeId,
                            Model model, HttpSession session, RedirectAttributes ra) {
        UserAccount user = currentUser(session);
        if (user == null) {
            ra.addFlashAttribute("errorMsg", "Please sign in to submit a loan application.");
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("schemes", loanService.getAllSchemes("ALL"));
        model.addAttribute("selectedSchemeId", schemeId);
        return "apply-loan";
    }

    @PostMapping("/apply")
    public String submitApplication(@RequestParam Long schemeId,
                                    @RequestParam double principalAmount,
                                    @RequestParam int tenureMonths,
                                    @RequestParam String employmentType,
                                    @RequestParam double monthlyIncome,
                                    @RequestParam int cibilScore,
                                    @RequestParam String loanPurpose,
                                    HttpSession session,
                                    RedirectAttributes ra) {
        UserAccount user = currentUser(session);
        if (user == null) {
            return "redirect:/login";
        }
        try {
            LoanApplication app = loanService.submitLoanApplication(
                    user, schemeId, principalAmount, tenureMonths, employmentType, monthlyIncome, cibilScore, loanPurpose);
            ra.addFlashAttribute("successMsg", "Loan application " + app.getApplicationRef() + " submitted! Monthly EMI: ₹" + app.getMonthlyEmi());
            return "redirect:/dashboard";
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", e.getMessage());
            return "redirect:/apply?schemeId=" + schemeId;
        }
    }

    @GetMapping("/dashboard")
    public String userDashboard(Model model, HttpSession session, RedirectAttributes ra) {
        UserAccount user = currentUser(session);
        if (user == null) {
            ra.addFlashAttribute("errorMsg", "Please sign in to access your Loan & EMI Dashboard.");
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("applications", loanService.getApplicationsForUser(user));
        return "dashboard";
    }

    @GetMapping("/loan/{id}/schedule")
    public String viewSchedule(@PathVariable Long id, Model model, HttpSession session, RedirectAttributes ra) {
        UserAccount user = currentUser(session);
        if (user == null) {
            return "redirect:/login";
        }
        LoanApplication app = loanService.getApplicationById(id);
        if (app == null) {
            ra.addFlashAttribute("errorMsg", "Loan record not found.");
            return "redirect:/dashboard";
        }
        model.addAttribute("user", user);
        model.addAttribute("loan", app);
        model.addAttribute("schedule", loanService.getSchedule(id));
        return "emi-schedule";
    }

    @PostMapping("/installment/{instId}/pay")
    public String payEmi(@PathVariable Long instId, @RequestParam Long loanId, RedirectAttributes ra) {
        loanService.payInstallment(instId);
        ra.addFlashAttribute("successMsg", "EMI installment paid successfully!");
        return "redirect:/loan/" + loanId + "/schedule";
    }

    @GetMapping("/admin/loans")
    public String adminPortal(Model model, HttpSession session, RedirectAttributes ra) {
        UserAccount user = currentUser(session);
        if (user == null || !"ADMIN".equalsIgnoreCase(user.getRole())) {
            ra.addFlashAttribute("errorMsg", "Admin access required.");
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("metrics", loanService.getDashboardMetrics());
        model.addAttribute("applications", loanService.getAllApplications());
        return "admin-loans";
    }

    @PostMapping("/admin/loans/{id}/decision")
    public String decideLoan(@PathVariable Long id,
                             @RequestParam String decision,
                             @RequestParam(required = false) String remarks,
                             HttpSession session,
                             RedirectAttributes ra) {
        UserAccount user = currentUser(session);
        if (user == null || !"ADMIN".equalsIgnoreCase(user.getRole())) {
            return "redirect:/login";
        }
        loanService.processLoanDecision(id, decision, remarks);
        ra.addFlashAttribute("successMsg", "Loan decision updated (" + decision + ").");
        return "redirect:/admin/loans";
    }
    @GetMapping("/admin/users")
    public String adminUsers(Model model, HttpSession session, RedirectAttributes ra) {
        UserAccount user = currentUser(session);
        if (user == null || !"ADMIN".equalsIgnoreCase(user.getRole())) {
            ra.addFlashAttribute("errorMsg", "Admin access required.");
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("users", loanService.getAllUsers());
        return "admin-users";
    }

    @GetMapping("/admin/users/{id}/edit")
    public String editUserPage(@PathVariable Long id,
                           Model model,
                           HttpSession session,
                           RedirectAttributes ra) {
        UserAccount adminUser = currentUser(session);
        if (adminUser == null || !"ADMIN".equalsIgnoreCase(adminUser.getRole())) {
            ra.addFlashAttribute("errorMsg", "Admin access required.");
            return "redirect:/login";
        }
        UserAccount targetUser = loanService.getUserById(id);
        if (targetUser == null) {
            ra.addFlashAttribute("errorMsg", "User not found.");
            return "redirect:/admin/users";
        }
        model.addAttribute("user", adminUser);
        model.addAttribute("editUser", targetUser);
        model.addAttribute("users", loanService.getAllUsers());
        return "admin-users";
    }

    @PostMapping("/admin/users/{id}/update")
    public String updateUser(@PathVariable Long id,
                             @RequestParam String fullName,
                             @RequestParam String email,
                             @RequestParam String phone,
                             @RequestParam String panNumber,
                             @RequestParam String role,
                             @RequestParam double monthlyIncome,
                             @RequestParam int cibilScore,
                             @RequestParam(defaultValue = "false") boolean instaEmiCardActive,
                             @RequestParam double emiCardLimit,
                             HttpSession session,
                             RedirectAttributes ra) {
        UserAccount adminUser = currentUser(session);
        if (adminUser == null || !"ADMIN".equalsIgnoreCase(adminUser.getRole())) {
            return "redirect:/login";
        }
        try {
            loanService.updateUserByAdmin(
                    id, fullName, email, phone, panNumber, role,
                    monthlyIncome, cibilScore, instaEmiCardActive, emiCardLimit
            );
            // Keep session user synced if admin updated their own profile
            if (adminUser.getId().equals(id)) {
                session.setAttribute("loggedInUser", loanService.getUserById(id));
            }
            ra.addFlashAttribute("successMsg", "User details updated successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", e.getMessage());
        }
        return "redirect:/admin/users";
    }
    
}
