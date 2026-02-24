/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.itcentrex.adapters.exceptions;

/**
 * @author ITCENTREX
 */
public class EntityNotExistsException extends RuntimeException {


    private static final long serialVersionUID = 4895993902340758983L;

    public EntityNotExistsException(String message) {
        super(message);
    }

}
