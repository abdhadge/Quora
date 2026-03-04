package com.example.quoraappclone.repository;

import com.example.quoraappclone.models.Question;
import com.example.quoraappclone.models.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface questionRepository extends JpaRepository<Question,Long> {

    @Query("SELECT q FROM Question q JOIN q.tags t WHERE t.id IN :tagIds")
    Page<Question> findQuestionByTagsIn(Set<Long> tagIds, Pageable pageable);


}
