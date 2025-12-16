package ra.md4_session03.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.md4_session03.model.DTO.QuestionDTO;
import ra.md4_session03.model.entity.Exam;
import ra.md4_session03.model.entity.Question;
import ra.md4_session03.service.ExamService;
import ra.md4_session03.service.QuestionService;

import java.util.List;

@Controller
@RequestMapping("/questions")
public class QuestionController {
    @Autowired
    private QuestionService questionService;
    @Autowired
    private ExamService examService;

    @GetMapping("/exam/{id}")
    public String exam(@PathVariable long id, Model model) {
        Exam exam = examService.findById(id);
        List<Question> questions = questionService.getQuestionsByExamId(id);
        model.addAttribute("exam", exam);
        model.addAttribute("questions", questions);
        model.addAttribute("examId", id);
        return "questionList";
    }
    @GetMapping("/exam/{id}/add")
    public String showAddQuestion(@PathVariable long id, Model model) {
        Exam exam = examService.findById(id);
        model.addAttribute("exam", exam);
        model.addAttribute("question", new QuestionDTO());
        return "addQuestion";
    }

    @PostMapping("/exam/{id}/add")
    public String addQuestion(@PathVariable long id, @Valid @ModelAttribute("question")QuestionDTO questionDTO,
                              BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("question", questionDTO);
            return "addQuestion";
        }
        Question savedQuestion = questionService.save(questionDTO, id);
        if (savedQuestion != null) {
            redirectAttributes.addFlashAttribute("message", "Add question successfully!");
            return "redirect:/questions/exam/" + id;
        } else {
            model.addAttribute("question", questionDTO);
            model.addAttribute("message", "Add question failed!");
            return "addQuestion";
        }
    }

}
