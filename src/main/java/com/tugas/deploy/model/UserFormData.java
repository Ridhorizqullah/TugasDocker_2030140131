package com.tugas.deploy.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserFormData {
    private String nama;
    private String nim;
    private String gender;
    private String category;
    private String message;
}
