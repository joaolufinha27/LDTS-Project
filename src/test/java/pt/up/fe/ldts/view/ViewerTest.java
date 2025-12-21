package pt.up.fe.ldts.view;

import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import pt.up.fe.ldts.gui.GUI;
import pt.up.fe.ldts.model.Position;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ViewerTest {

    @Test
    void testViewerDrawSequence() throws IOException {
        // 1. Preparar mocks
        GUI guiMock = mock(GUI.class);
        String modelMock = "TestModel";

        // Criar uma implementação anónima de Viewer para testar a lógica base
        Viewer<String> viewer = new Viewer<>(modelMock) {
            @Override
            public void draw(String model, GUI gui) {
                // Simular uma operação de desenho para verificar se é chamada
                gui.drawText(new Position(0, 0), model, "#FFFFFF");
            }
        };

        // 2. Executar o método principal
        viewer.draw(guiMock);

        // 3. Verificar a ORDEM exata das chamadas (Crucial para matar mutantes!)
        InOrder inOrder = inOrder(guiMock);

        // Tem de limpar o ecrã primeiro
        inOrder.verify(guiMock).clear();

        // Tem de executar o desenho do modelo (chamando o nosso método abstrato)
        inOrder.verify(guiMock).drawText(any(Position.class), eq("TestModel"), anyString());

        // Tem de atualizar o ecrã no fim
        inOrder.verify(guiMock).refresh();
    }

    @Test
    void testGetModel() {
        String model = "ModeloTeste";
        Viewer<String> viewer = new Viewer<>(model) {
            @Override
            public void draw(String model, GUI gui) {}
        };

        assertEquals(model, viewer.getModel());
    }
}