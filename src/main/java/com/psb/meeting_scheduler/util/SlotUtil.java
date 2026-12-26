package com.psb.meeting_scheduler.util;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public final class SlotUtil {

    private SlotUtil() {
    }

    public static List<LocalTime> generateAllSlots() {

        List<LocalTime> slots = new ArrayList<>();

        LocalTime current = LocalTime.of(9, 0);

        while (!current.isAfter(LocalTime.of(17, 30))) {

            slots.add(current);

            current = current.plusMinutes(30);
        }

        return slots;
    }
}
