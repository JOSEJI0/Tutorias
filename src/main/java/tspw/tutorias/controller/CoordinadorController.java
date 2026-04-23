package tspw.tutorias.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import tspw.tutorias.service.EvidenciaService;
import tspw.tutorias.service.GrupoTutoriaService;
import tspw.tutorias.service.SesionService;

import java.time.LocalDate;

@Controller
@RequestMapping("/coordinador")
public class CoordinadorController {

    @Autowired
    private EvidenciaService evidenciaService;

    @Autowired
    private GrupoTutoriaService grupoTutoriaService;

    @Autowired
    private SesionService sesionService;

    // Mostrar panel principal del coordinador
    @GetMapping("/panel")
    public String mostrarDashboardCoordinador(Model model) {
        model.addAttribute("evidenciasPendientes", evidenciaService.obtenerEvidenciasPendientes());
        model.addAttribute("totalTutores", 15); // Simulado por ahora
        model.addAttribute("alertasAcademicas", 4);
        return "coordinador/dashboard-coordinador";
    }

    // Mostrar centro de búsquedas
    @GetMapping("/busquedas")
    public String mostrarCentroDeBusquedas() {
        return "coordinador/busquedas";
    }

    // Buscar tutores por periodo
    @GetMapping("/buscar-tutores")
    public String buscarTutoresPorSemestre(@RequestParam("idPeriodo") Integer idPeriodo, Model model) {
        model.addAttribute("resultados", grupoTutoriaService.buscarTutoriasPorPeriodo(idPeriodo));
        model.addAttribute("periodoId", idPeriodo);
        return "coordinador/resultados-tutores";
    }

    // Buscar historial de un alumno
    @GetMapping("/buscar-historial-alumno")
    public String buscarHistorialAlumno(@RequestParam("idEstudiante") Integer idEstudiante, Model model) {
        model.addAttribute("resultados", grupoTutoriaService.buscarHistorialTutoriasDeEstudiante(idEstudiante));
        model.addAttribute("estudianteId", idEstudiante);
        return "coordinador/resultados-historial";
    }

    // Buscar actividades por fecha
    @GetMapping("/buscar-actividades")
    public String buscarActividadesPorFecha(@RequestParam("fecha") LocalDate fecha, Model model) {
        model.addAttribute("resultados", sesionService.buscarActividadesPorFecha(fecha));
        model.addAttribute("fechaBusqueda", fecha);
        return "coordinador/resultados-actividades";
    }

    // Validar evidencia (aprobar/rechazar)
    @PostMapping("/validar-evidencia")
    public String validarEvidencia(@RequestParam("idEvidencia") Integer idEvidencia,
                                   @RequestParam("estatus") String estatus,
                                   @RequestParam(value = "notas", required = false) String notas) {
        evidenciaService.validarEvidencia(idEvidencia, estatus, notas);
        return "redirect:/coordinador/panel?exito=evidencia_validada";
    }
}