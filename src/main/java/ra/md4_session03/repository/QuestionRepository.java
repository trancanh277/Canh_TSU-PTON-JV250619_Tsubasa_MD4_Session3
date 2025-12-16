package ra.md4_session03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.md4_session03.model.entity.Question;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByExamId(Long examId);
}
