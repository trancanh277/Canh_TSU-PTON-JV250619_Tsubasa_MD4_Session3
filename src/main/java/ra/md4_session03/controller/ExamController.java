package ra.md4_session03.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.md4_session03.model.DTO.ExamDTO;
import ra.md4_session03.model.entity.Exam;
import ra.md4_session03.service.ExamService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/exams")
public class ExamController {
    @Autowired
    private ExamService examService;

    @GetMapping
    public  String findAll (@RequestParam(name = "page", defaultValue = "0") int page,
                    @RequestParam(name = "size", defaultValue = "5") int size,
                    @RequestParam(name = "search", required = false) String search,
                    Model model) {
        Page<Exam> examPage = examService.findAll(PageRequest.of(page, size), search);
        List<Integer> pages = new ArrayList<Integer>();
        for (int i = 0; i < examPage.getTotalPages(); i++) {
            pages.add(i);
        }
        model.addAttribute("exams", examPage.getContent());
        model.addAttribute("pages", pages);
        model.addAttribute("page", page);
        model.addAttribute("search", search);
        model.addAttribute("exam", new ExamDTO());
        return "examList";
    }
@GetMapping("/add")
public String showAddExam(Model model) {
    model.addAttribute("exam", new ExamDTO());
    return "addExam";
}
@PostMapping("/add")
    public String addExam(@Valid @ModelAttribute("exam") ExamDTO examDTO, BindingResult bindingResult,
                          Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("exam", examDTO);
            return "examList";
        }
        Exam exam = examService.save(examDTO);
        if (exam != null) {
            redirectAttributes.addFlashAttribute("message", "Add exam successfully!");
            return "redirect:/exams";
        } else {
            model.addAttribute("exam", examDTO);
            model.addAttribute("error", "Add exam failed!");
            return "addExam";
        }

    }
}
