package com.example.quoraappclone.services;

import com.example.quoraappclone.dtos.tagDTO;
import com.example.quoraappclone.models.Tag;
import com.example.quoraappclone.repository.tagRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class tagService {

    private tagRepository tagRepository;

    public void setTagRepository(tagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<Tag> getTags() {
        return tagRepository.findAll();
    }

    public Tag createTag(tagDTO tagdto) {
        Tag tag = new Tag();
        tag.setName(tagdto.getName());
        return tagRepository.save(tag);
    }

    public void deleteTag(long id) {
        tagRepository.deleteById(id);
    }

    public Optional<Tag> getTagById(long id) {
        return tagRepository.findById(id);
    }

}
