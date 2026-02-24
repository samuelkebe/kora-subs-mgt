/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.itcentrex.adapters.exceptions;

/**
 * @author ITCENTREX
 */
public class EntityAlreadyExistsException extends RuntimeException {

    private static final long serialVersionUID = 5039396320941162248L;

    public EntityAlreadyExistsException(String message) {
        super(message);
    }

}
