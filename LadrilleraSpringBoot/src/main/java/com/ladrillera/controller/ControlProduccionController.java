package com.ladrillera.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ladrillera.entity.ControlProduccion;
import com.ladrillera.entity.Linea;
import com.ladrillera.entity.Obrero;
import com.ladrillera.entity.Producto;
import com.ladrillera.service.ControlProduccionService;
import com.ladrillera.service.LineaService;
import com.ladrillera.service.ObreroService;
import com.ladrillera.service.ProductoService;

@Controller
@RequestMapping("/gestioncontrolproduccion")
public class ControlProduccionController {

    @Autowired
    private ControlProduccionService cpService;
    
    @Autowired private ObreroService obreroService;
    @Autowired private LineaService lineaService;
    @Autowired private ProductoService productoService;

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("mensaje", "Bienvenido al módulo de Producción");
        model.addAttribute("listaProduccion", cpService.listar()); 
        
        
        model.addAttribute("obreros", obreroService.filtrar());
        model.addAttribute("lineas", lineaService.filtrar());
        model.addAttribute("productos", productoService.filtrar());
        
        
        ControlProduccion cp = new ControlProduccion();
        cp.setObrero(new Obrero());
        cp.setLinea(new Linea());
        cp.setProducto(new Producto());
        model.addAttribute("control", cp);
        
        return "ControlProduccion/mantProduccion"; 
    }

    @PostMapping("/registrar")
    public String registrar(ControlProduccion obj, RedirectAttributes redirect) {
       
        
    	try {
         
            if (obj.getObrero() != null && obj.getObrero().getIdObrero() == 0) obj.setObrero(null);
            if (obj.getLinea() != null && obj.getLinea().getIdLinea() == 0) obj.setLinea(null);
            if (obj.getProducto() != null && obj.getProducto().getIdProducto() == 0) obj.setProducto(null);
            
            System.out.println("DEBUG: Intentando guardar: " + obj.toString()); 
            
            cpService.registrar(obj);
            
            redirect.addFlashAttribute("mensajeExito", "Registro guardado correctamente");
        } catch (Exception e) {
            System.err.println("ERROR AL GUARDAR: " + e.getMessage());
            e.printStackTrace(); 
            redirect.addFlashAttribute("mensajeError", "Error al guardar: " + e.getMessage());
        }
        return "redirect:/gestioncontrolproduccion/lista";
    }

    @GetMapping("/buscar/{id}")
    @ResponseBody
    public ControlProduccion buscarPorId(@PathVariable int id) {
        return cpService.buscarPorId(id);
    }

    @PostMapping("/actualizar")
    public String actualizar(ControlProduccion obj, RedirectAttributes redirect) {
        cpService.actualizar(obj);
        redirect.addFlashAttribute("mensajeExito", "Registro actualizado");
        return "redirect:/gestioncontrolproduccion/lista";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id, RedirectAttributes redirect) {
        cpService.eliminar(id);
        redirect.addFlashAttribute("mensajeExito", "Registro eliminado");
        return "redirect:/gestioncontrolproduccion/lista";
    }
}