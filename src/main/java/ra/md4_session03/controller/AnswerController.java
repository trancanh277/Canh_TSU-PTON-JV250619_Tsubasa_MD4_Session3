package ra.md4_session03.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.md4_session03.model.DTO.AnswerDTO;
import ra.md4_session03.model.entity.Answer;
import ra.md4_session03.model.entity.Question;
import ra.md4_session03.service.AnswerService;
import ra.md4_session03.service.QuestionService;

@Controller
@RequestMapping("/answers")
public class AnswerController {
    @Autowired
    private AnswerService answerService;
    @Autowired
    private QuestionService questionService;

    @GetMapping("/questions/{id}")
    public String getAnswer(@PathVariable long id, Model model){
        Question question = questionService.findById(id);
        model.addAttribute("question", question);
        model.addAttribute("answers", answerService.getAnswer(id));
        model.addAttribute("id", id);
        model.addAttribute("answerDTO", new AnswerDTO());
        return "questionDetail";
    }
    @PostMapping("/questions/{id}/add")
    public String showAddAnswer(@PathVariable long id, @Valid @ModelAttribute("answer") AnswerDTO answerDTO,
                                BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("answerDTO", answerDTO);
            return "questionDetail";
        }
        Answer answer = answerService.save(answerDTO, id);
        return "redirect:/answers/questions/" + id;
    }
}
