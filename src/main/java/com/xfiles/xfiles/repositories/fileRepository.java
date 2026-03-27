package com.xfiles.xfiles.repositories;

import com.xfiles.xfiles.models.fileModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class fileRepository {
    private List<fileModel> fileList = new ArrayList<>();

    public fileRepository() {
        fileList.add(new fileModel(
                1,
                "Chupacabras",
                "Criptonido",
                4,
                true,
                1000.1,
                "27/03/2026"
        ));

        fileList.add(new fileModel(
                2,
                "Incidente Roswell",
                "Extraterrestre",
                5,
                false,
                5000.35,
                "22/10/1993"

        ));

        fileList.add(new fileModel(
                3,
                "Fantasma de la Opera",
                "Espiritual",
                2,
                true,
                2000.50,
                "22/05/1892"
        ));
    }

    public List<fileModel> showFileList() {
        return fileList;
    }

    public fileModel searchFileByID(int id) {
        for (fileModel file : fileList) {
            if (file.getId() == id) {
                return file;
            }
        }
        return null;
    }

    public fileModel registerFile (fileModel file) {
        fileList.add(file);
        return file;
    }

    public fileModel updateFile (fileModel file) {
        int id = 0;
        int idPosition = 0;
        for (int i = 0; i < fileList.size(); i++) {
            if (fileList.get(i).getId() == file.getId()) {
                id = file.getId();
                idPosition = 1;
            }
        }

        fileModel newFile = new fileModel();

        newFile.setId(id);
        newFile.setTag(file.getTag());
        newFile.setType(file.getType());
        newFile.setDangerLevel(file.getDangerLevel());
        newFile.setConfirmed(file.isConfirmed());
        newFile.setCost(file.getCost());
        newFile.setSightingDate(file.getSightingDate());

        fileList.set(idPosition, newFile);
        return newFile;
    }

    public List<fileModel> showRedAlert() {
        List<fileModel> redAlert = new ArrayList<>();

        for (fileModel file : fileList) {
            if (file.getDangerLevel() > 7) {
                redAlert.add(file);
            }
        }
        return redAlert;
    }

    public List<fileModel> showSpiritual() {
        List<fileModel> spiritualFiles = new ArrayList<>();

        for (fileModel file : fileList) {
            if (file.getType().equals("Espiritual")) {
                spiritualFiles.add(file);
            }
        }
        return spiritualFiles;
    }
}
