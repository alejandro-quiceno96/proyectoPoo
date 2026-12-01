package Vistas;

import Controlador.ControlPS5;
import Controlador.GestorAudio;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

/**
 * Coordina la navegación entre la bienvenida, las instrucciones, el juego y las zonas.
 */
public class VentanaPrincipal extends JFrame {

    private Image logoUAM;
    private PanelBienvenida panelBienvenida;
    private PanelJuego panelJuego;
    private PanelInstrucciones panelInstrucciones;
    private PanelZonas panelZonas;

    // Para prender y apagar la música
    private boolean musicaActiva = true;
    private boolean enJuego = false;

    // Timer que lee el control de PS5 en todas las pantallas
    private Timer timerControl;

    /**
     * Crea la ventana principal y conecta los eventos de navegación.
     */
    public VentanaPrincipal() {

        setTitle("PÁRAMO - El Guardián del Frailejón");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        cargarLogo();

        // Panel de bienvenida
        panelBienvenida = new PanelBienvenida();
        panelBienvenida.getBtnIniciar().addActionListener(e -> iniciarJuego());
        panelBienvenida.getBtnInstrucciones().addActionListener(e -> mostrarInstrucciones());
        panelBienvenida.getBtnZonas().addActionListener(e -> {
            GestorAudio.getInstancia().reproducirEfecto("BOTON");
            mostrarZonasDesdeMenu();
        });

        panelBienvenida.getBtnMusica().addActionListener(e -> {
            GestorAudio.getInstancia().reproducirEfecto("BOTON");
            alternarMusica();
        });
        add(panelBienvenida, BorderLayout.CENTER);

        // Panel de instrucciones (se muestra al presionar INSTRUCCIONES)
        panelInstrucciones = new PanelInstrucciones();
        panelInstrucciones.getBtnVolver().addActionListener(e -> volverAlMenu());

        // Panel de zonas contaminadas (se limpian con las gotas recogidas)
        panelZonas = new PanelZonas();
        panelZonas.getBtnVolver().addActionListener(e -> {
            GestorAudio.getInstancia().reproducirEfecto("BOTON");
            volverDeZonas();
        });

        // Panel inferior de créditos
        add(crearPanelCreditos(), BorderLayout.SOUTH);

        setResizable(false);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        iniciarControl();
    }

    // Revisa el control de PS5 cada 16 ms (igual que el juego)
    private void iniciarControl() {
        ControlPS5 control = ControlPS5.getInstancia();

        timerControl = new Timer(16, e -> {
            control.actualizar();

            // Si hay una ventanita abierta (pedir nombre o contraseña) no se hace nada
            if (!isActive()) {
                return;
            }

            if (enJuego && panelJuego != null) {
                panelJuego.usarControl(control);
            } else if (panelBienvenida.getParent() != null) {
                // Menú: X inicia, Triángulo instrucciones, Cuadrado zonas, Options música
                if (control.equis()) panelBienvenida.getBtnIniciar().doClick();
                else if (control.triangulo()) panelBienvenida.getBtnInstrucciones().doClick();
                else if (control.cuadrado()) panelBienvenida.getBtnZonas().doClick();
                else if (control.options()) panelBienvenida.getBtnMusica().doClick();
            } else if (panelInstrucciones.getParent() != null) {
                if (control.circulo()) panelInstrucciones.getBtnVolver().doClick();
            } else if (panelZonas.getParent() != null) {
                if (control.circulo()) panelZonas.getBtnVolver().doClick();
            }
        });
        timerControl.start();
    }

    private void cargarLogo() {

        URL ruta = getClass().getResource(
                "/resources/images/logoUAM.png"
        );

        if (ruta != null) {
            logoUAM = new ImageIcon(ruta).getImage();
        } else {
            System.out.println("No se encontró el logo UAM");
        }
    }

    private JPanel crearPanelCreditos() {

        JPanel panel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D dibujo = (Graphics2D) g.create();

                dibujo.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                dibujo.setRenderingHint(
                        RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON
                );

                dibujo.setRenderingHint(
                        RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_BICUBIC
                );

                // Rectángulo de fondo
                dibujo.setColor(new Color(20, 45, 35));
                dibujo.fillRect(0, 0, getWidth(), getHeight());

                // Línea decorativa superior
                dibujo.setColor(new Color(155, 175, 119));
                dibujo.fillRect(0, 0, getWidth(), 2);

                // Fondo blanco para el logo
                dibujo.setColor(Color.WHITE);
                dibujo.fillRoundRect(
                        10, 5,
                        125, getHeight() - 10,
                        12, 12
                );

                // Logo de la universidad
                if (logoUAM != null) {

                    // Tamaño máximo del logo
                    int anchoMaximo = 200;
                    int altoMaximo = 120;

                    // Conservar las proporciones originales
                    double escala = Math.min(
                            (double) anchoMaximo / logoUAM.getWidth(this),
                            (double) altoMaximo / logoUAM.getHeight(this)
                    );

                    int anchoLogo = (int) (
                            logoUAM.getWidth(this) * escala
                    );

                    int altoLogo = (int) (
                            logoUAM.getHeight(this) * escala
                    );

                    // Centrar horizontal y verticalmente
                    int xLogo = 10 + (125 - anchoLogo) / 2;
                    int yLogo = (getHeight() - altoLogo) / 2;

                    // Dibujar el logo
                    dibujo.drawImage(
                            logoUAM,
                            xLogo, yLogo,
                            anchoLogo, altoLogo,
                            this
                    );

                } else {

                    dibujo.setColor(Color.DARK_GRAY);
                    dibujo.setFont(new Font("Arial", Font.BOLD, 13));
                    dibujo.drawString("LOGO UAM", 35, 45);
                }

                // Espacio disponible para los textos
                int inicioTexto = 145;
                int anchoTexto = getWidth() - inicioTexto - 15;

                // Nombre de la materia
                String materia = "Programación Orientada a Objetos";

                dibujo.setFont(new Font("Arial", Font.BOLD, 16));
                dibujo.setColor(new Color(234, 195, 68));

                FontMetrics fm = dibujo.getFontMetrics();

                int xMateria = inicioTexto
                        + (anchoTexto - fm.stringWidth(materia)) / 2;

                dibujo.drawString(materia, xMateria, 28);

                // Nombres de los integrantes
                String[] integrantes = {
                        "Michel Dahiana Rivera Cardona",
                        "Jacobo Castañeda Alarcon",
                        "Diego Alejandro Quiceno Hernandez"
                };

                dibujo.setFont(new Font("Arial", Font.PLAIN, 11));
                dibujo.setColor(Color.WHITE);

                fm = dibujo.getFontMetrics();

                // Calcular el ancho total de los nombres
                int anchoNombres = 0;
                int separacion = 18;

                for (String nombre : integrantes) {
                    anchoNombres += fm.stringWidth(nombre);
                }

                anchoNombres += separacion * (integrantes.length - 1);

                // Centrar los nombres horizontalmente
                int x = inicioTexto
                        + (anchoTexto - anchoNombres) / 2;

                for (int i = 0; i < integrantes.length; i++) {

                    dibujo.setColor(Color.WHITE);
                    dibujo.drawString(integrantes[i], x, 55);

                    x += fm.stringWidth(integrantes[i]);

                    // Separador vertical entre integrantes
                    if (i < integrantes.length - 1) {

                        dibujo.setColor(new Color(155, 175, 119));

                        dibujo.drawLine(
                                x + separacion / 2, 44,
                                x + separacion / 2, 59
                        );

                        x += separacion;
                    }
                }

                dibujo.dispose();
            }
        };

        panel.setPreferredSize(new Dimension(770, 80));

        return panel;
    }
    private void iniciarJuego() {
        // 0. Reproduce el efecto de iniciar y cambia la música de fondo en su hilo
        GestorAudio.getInstancia().reproducirEfecto("INICIAR");
        if (musicaActiva) {
            GestorAudio.getInstancia().reproducirMusica("GAMEPLAY", -6.0f);
        }
        enJuego = true;

        // 1. Detiene el timer del menú para liberar recursos
        panelBienvenida.detenerAnimacion();

        // 2. Quita el panel de bienvenida del centro y pone el panel del juego
        remove(panelBienvenida);
        panelJuego = new PanelJuego();
        panelJuego.getBtnReintentar().addActionListener(e ->{GestorAudio.getInstancia().reproducirEfecto("BOTON"); reintentarJuego();});
        panelJuego.getBtnMenu().addActionListener(e -> {GestorAudio.getInstancia().reproducirEfecto("BOTON"); volverAlMenuDesdeJuego();});
        panelJuego.getBtnZonas().addActionListener(e -> {GestorAudio.getInstancia().reproducirEfecto("BOTON");mostrarZonasDesdeJuego();});
        panelJuego.getBtnMusica().addActionListener(e -> {GestorAudio.getInstancia().reproducirEfecto("BOTON");alternarMusica();});
        actualizarTextoMusica();
        add(panelJuego, BorderLayout.CENTER);

        // 3. Refresca la ventana
        revalidate();
        repaint();

        panelJuego.requestFocusInWindow();
    }

    // Cambia el panel de bienvenida por el de instrucciones
    private void mostrarInstrucciones() {

        GestorAudio.getInstancia().reproducirEfecto("BOTON");

        panelBienvenida.detenerAnimacion();

        remove(panelBienvenida);
        add(panelInstrucciones, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    // Regresa del panel de instrucciones al menú principal
    private void volverAlMenu() {

        GestorAudio.getInstancia().reproducirEfecto("BOTON");

        remove(panelInstrucciones);
        add(panelBienvenida, BorderLayout.CENTER);

        panelBienvenida.reanudarAnimacion();

        revalidate();
        repaint();
    }

    // Botón "Jugar de nuevo" de la pantalla final
    private void reintentarJuego() {

        panelJuego.reiniciar();
    }

    // Botón "Menú" de la pantalla final
    private void volverAlMenuDesdeJuego() {

        enJuego = false;
        panelJuego.detenerJuego();
        remove(panelJuego);
        add(panelBienvenida, BorderLayout.CENTER);

        panelBienvenida.reanudarAnimacion();

        revalidate();
        repaint();
    }

    // Botón "Zonas contaminadas" del menú
    private void mostrarZonasDesdeMenu() {

        panelBienvenida.detenerAnimacion();
        remove(panelBienvenida);

        panelZonas.actualizar();
        add(panelZonas, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    // Botón "Zonas" de la pantalla final del juego
    private void mostrarZonasDesdeJuego() {

        enJuego = false;
        panelJuego.detenerJuego();
        remove(panelJuego);

        panelZonas.actualizar();
        add(panelZonas, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    // Desde las zonas siempre se vuelve al menú
    private void volverDeZonas() {

        remove(panelZonas);
        add(panelBienvenida, BorderLayout.CENTER);

        panelBienvenida.reanudarAnimacion();

        revalidate();
        repaint();
    }

    // Prende o apaga la música usando el GestorAudio
    private void alternarMusica() {

        musicaActiva = !musicaActiva;
        GestorAudio.getInstancia().setMusicaHabilitada(musicaActiva);

        if (musicaActiva) {
            if (enJuego) {
                GestorAudio.getInstancia().reproducirMusica("GAMEPLAY", -6.0f);
            } else {
                GestorAudio.getInstancia().reproducirMusica("MENU", -5.0f);
            }
        } else {
            GestorAudio.getInstancia().detenerMusica();
        }

        actualizarTextoMusica();
    }

    private void actualizarTextoMusica() {

        String texto = musicaActiva ? "MÚSICA: SÍ" : "MÚSICA: NO";

        panelBienvenida.getBtnMusica().setText(texto);
        if (panelJuego != null) {
            panelJuego.getBtnMusica().setText(texto);
        }
    }


}