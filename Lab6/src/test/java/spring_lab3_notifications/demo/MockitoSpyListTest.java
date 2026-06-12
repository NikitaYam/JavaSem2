package spring_lab3_notifications.demo;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

/** Самостоятельное задание: {@code spy()} на списке и проверка {@code add()}. */
class MockitoSpyListTest {

    @Test
    void spyList_recordsAddInteraction() {
        List<String> list = new ArrayList<>();
        List<String> spyList = spy(list);

        spyList.add("Spring");

        verify(spyList, times(1)).add("Spring");
    }
}
