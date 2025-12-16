package ra.md4_session03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_session03.model.DTO.AnswerDTO;
import ra.md4_session03.model.entity.Answer;
import ra.md4_session03.model.entity.Question;
import ra.md4_session03.repository.AnswerRepository;

import java.util.List;

@Service
public class AnswerService {
    @Autowired
    public AnswerRepository answerRepository;
    @Autowired
    private QuestionService questionService;

    public List<Answer> getAnswer(long id) {
        return answerRepository.findAllByQuestionId(id);
    }
    public Answer save(AnswerDTO answerDTO, long questionId){
        Question question = questionService.findById(questionId);
        Answer answer = new Answer();
        answer.setQuestion(question);
        answer.setContent(answerDTO.getContent());
        answer.setCorrect(answerDTO.getCorrect());
        return answerRepository.save(answer);
    }
}
