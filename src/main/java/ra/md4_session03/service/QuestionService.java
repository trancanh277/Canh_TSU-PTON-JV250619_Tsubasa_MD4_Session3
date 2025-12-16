package ra.md4_session03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_session03.model.DTO.QuestionDTO;
import ra.md4_session03.model.entity.Exam;
import ra.md4_session03.model.entity.Question;
import ra.md4_session03.repository.QuestionRepository;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private ExamService examService;

    public List<Question> getQuestionsByExamId(Long examId) {
        return questionRepository.findByExamId(examId);

    }
    public  Question save(QuestionDTO questionDTO, long examId){
        Exam exam = examService.findById(examId);
        Question question = Question
                .builder()
                .exam(exam)
                .content(questionDTO.getContent())
                .build();
        return questionRepository.save(question);
    }
    public Question findById(Long id){
        return questionRepository.findById(id).orElse(null);
    }
}