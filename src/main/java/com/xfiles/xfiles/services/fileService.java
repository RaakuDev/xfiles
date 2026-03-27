package com.xfiles.xfiles.services;

import com.xfiles.xfiles.models.fileModel;
import com.xfiles.xfiles.repositories.fileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class fileService {

    @Autowired
    private fileRepository fileRepository;

    public List<fileModel> getFiles(){
        return fileRepository.showFileList();
    }

    public fileModel getFilesByID(int id) {
        return fileRepository.searchFileByID(id);
    }

    public fileModel postFile(fileModel file) {
        return fileRepository.registerFile(file);
    }

    public fileModel putFile(fileModel file) {
        return fileRepository.updateFile(file);
    }

    public List<fileModel> getRedAlert() {
        return fileRepository.showRedAlert();
    }

    public List<fileModel> getSpiritualFiles() {
        return fileRepository.showSpiritual();
    }

}
