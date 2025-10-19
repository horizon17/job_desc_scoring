package com.alexxwhite.jdscoring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.websocket.server.PathParam;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/api/v1/")
public class RestController {

    //@Autowired
    private FileController fileController;

    @Autowired
    private FileUtility fileUtility;

    @GetMapping("/{id}")
    public ResponseEntity getUserById(@PathVariable String id,
                                      @RequestParam(name = "move", required = false) boolean move) {

        //fileUtility.
        if (move) {
            try {
                fileUtility.moveToArchive(id);
            } catch (ResponseStatusException e) {
                System.out.println("error file not found");
            }
        } else {
            fileController.openLocalFile(id);
        }
        return ResponseEntity.ok().build();
    }

    @GetMapping("/test/{id}")
    public void getAnyById(@PathVariable Long id) {
        if (id == 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    String.format("{\"code\":\"400.202\",\"description\":\"Bad request.\"}"));


        }
        System.out.println("here");

        if (id == 666) {
            throw new RuntimeException();

        }
        System.out.println("666 here");
    }

}

