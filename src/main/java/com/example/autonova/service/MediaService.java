package com.example.autonova.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.autonova.entity.Media;
import com.example.autonova.repository.MediaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class MediaService {

    private final Cloudinary cloudinary;
    private final MediaRepository mediaRepository;

    public MediaService(Cloudinary cloudinary, MediaRepository mediaRepository) {
        this.cloudinary = cloudinary;
        this.mediaRepository = mediaRepository;
    }

    @SuppressWarnings("unchecked")
    public Media uploadImage(MultipartFile file) throws IOException {
        Map<String, Object> uploadResult = (Map<String, Object>) cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
        
        Media media = new Media();
        media.setPublicId((String) uploadResult.get("public_id"));
        media.setUrl((String) uploadResult.get("secure_url"));
        media.setFormat((String) uploadResult.get("format"));
        media.setWidth((Integer) uploadResult.get("width"));
        media.setHeight((Integer) uploadResult.get("height"));
        
        return mediaRepository.save(media);
    }
}
