package pt.up.fe.ldts.model.menu;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    @Test
    void testMenuNavigation() {
        Menu menu = new Menu();

        // menu comeca no start (indice 0)
        assertTrue(menu.isSelected(0));
        assertFalse(menu.isSelected(1));

        // descer para exit (indice 1)
        menu.nextEntry();
        assertTrue(menu.isSelected(1));
        assertFalse(menu.isSelected(0));

        // dar a volta para o inicio (wrap around)
        menu.nextEntry();
        assertTrue(menu.isSelected(0));
    }

    @Test
    void testMenuBackwards() {
        Menu menu = new Menu();

        // subir quando esta no topo (deve ir para o ultimo: exit)
        menu.previousEntry();
        assertTrue(menu.isSelected(1));

        // subir de novo (volta ao start)
        menu.previousEntry();
        assertTrue(menu.isSelected(0));
    }

    @Test
    void testMenuContent() {
        Menu menu = new Menu();

        // verificar se textos estao certos
        assertEquals("Start", menu.getEntry(0));
        assertEquals("Exit", menu.getEntry(1));
        assertEquals(2, menu.getNumberEntries());
    }
}