package ra.md4_session03.service;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.md4_session03.model.DTO.ExamDTO;
import ra.md4_session03.model.entity.Exam;
import ra.md4_session03.repository.ExamRepository;

@Service
public class ExamService {
    @Autowired
    private ExamRepository examRepository;

    public Page<Exam> findAll(Pageable pageable, String search) {
        return examRepository.findAllAndSearch(pageable, search);
    }
    public Exam save(ExamDTO examDTO){
        Exam exam = Exam
                .builder()
                .title(examDTO.getTitle())
                .description(examDTO.getDescription())
                .build();
        return examRepository.save(exam);
    }
    public Exam findById(Long id){
        return examRepository.findById(id).orElse(null);
    }
    public Exam findExamByTitle(String title){
        return examRepository.findAllAndSearch(Pageable.unpaged(), title).getContent().stream().findFirst().orElse(null);
    }

}
