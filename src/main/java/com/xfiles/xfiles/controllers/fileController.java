package com.xfiles.xfiles.controllers;

import com.xfiles.xfiles.models.fileModel;
import com.xfiles.xfiles.services.fileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/evidencias")
public class fileController {
    @Autowired
    private fileService fileService;

    @GetMapping
    public List<fileModel> listFiles(){
        return fileService.getFiles();
    }

    @PostMapping
    public fileModel addFiles(@RequestBody fileModel file) {
        return fileService.postFile(file);
    }

    @GetMapping("{folio}")
    public fileModel idSearchFile(@PathVariable int id) {
        return fileService.getFilesByID(id);
    }

    @PutMapping("{folio}")
    public fileModel modifyFile(@PathVariable int id, @RequestBody fileModel file) {
        return fileService.putFile(file);
    }
}
