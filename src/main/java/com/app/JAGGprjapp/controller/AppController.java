package com.app.JAGGprjapp.controller;


import com.app.JAGGprjapp.dao.PersonasDAO;
import com.app.JAGGprjapp.models.PersonasJAGG;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;

@Controller

public class AppController {
    @RequestMapping("/")
    public String index(Model modeloJAGG){
        PersonasDAO personasDao = new PersonasDAO();
        ArrayList<PersonasJAGG> listado;

        listado = personasDao.listadoPersonas();
        modeloJAGG.addAttribute("personaJAGG", listado);
        modeloJAGG.addAttribute("mensaje", "");


        return "index";

    }

    @RequestMapping("/eliminar/persona/{id}")
    public String eliminarPersona(Model modelo, @PathVariable int id){
        int eliminado;
        PersonasDAO personasDAO = new PersonasDAO();
        ArrayList<PersonasJAGG> listado;
        eliminado = personasDAO.eliminarPersona(id);

        if (eliminado > 0){
            modelo.addAttribute("mensaje","El usuario se elimino correctamente ");

        }else{
            modelo.addAttribute("mensaje","El usuario no se elimino correctamente por un error");

        }
        return "/";

    }

    @RequestMapping("/editar/persona/{id}")
    public String editarPersona(Model modelo, @PathVariable int id){
        PersonasDAO personasDAO= new PersonasDAO();
        PersonasJAGG persona;

        persona = personasDAO.consultarPersona(id);
        if(persona!=null){
            modelo.addAttribute("persona", persona);
        }
        return "editar";
    }

    @RequestMapping("/actualizar")
    public String actualizarPersona(Model modelo, PersonasJAGG persona){
        int actualizado;
        PersonasDAO personasDao = new PersonasDAO();
        ArrayList<PersonasJAGG> listado;

        actualizado = personasDao.actualizarPersona(persona);

        if (actualizado > 0){
            listado = personasDao.listadoPersonas();
            modelo.addAttribute("personas", listado);
            modelo.addAttribute("mensaje","Registro actualizado");
        }else{
            modelo.addAttribute("mensaje", "Ah courrido un error al intentar actualizar");
        }

        return "/index";
    }

    @RequestMapping("/insertar/persona")
    public String insertarPersona(Model modeloJAGG, PersonasJAGG persona){
        int insertado;
        PersonasDAO personasDao = new PersonasDAO();
        ArrayList<PersonasJAGG> listado;

        insertado = personasDao.crearPersona(persona);
        if (insertado > 0){
            listado = personasDao.listadoPersonas();
            modeloJAGG.addAttribute("personas", listado);
            modeloJAGG.addAttribute("mensaje", "registro onsertado correctamente");
        } else {
            modeloJAGG.addAttribute("mensaje", "error al intentar insertado los datos");
        }

        return "index";
    }

}
