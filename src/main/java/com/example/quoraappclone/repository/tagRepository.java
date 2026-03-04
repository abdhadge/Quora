package com.example.quoraappclone.repository;

import com.example.quoraappclone.models.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface tagRepository extends JpaRepository<Tag,Long> {
}
