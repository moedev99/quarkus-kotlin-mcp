package tools

import io.quarkiverse.mcp.server.Tool
import io.quarkiverse.mcp.server.ToolArg
import io.quarkiverse.mcp.server.ToolCallException
import org.jboss.logging.Logger
import java.time.LocalDate

data class RoomInfo(
    val id: Int,
    val name: String,
    val seats: Int = 1
)

data class Room(val availableRooms: List<RoomInfo>)

data class Booking(
    val roomId: Int,
    val day: LocalDate,
    val hour: Int
)

/** In-memory stand-in for a database. */
object RoomDatabase {
    val rooms = listOf(
        RoomInfo(id = 1, name = "Room A", seats = 4),
        RoomInfo(id = 2, name = "Room B", seats = 8),
        RoomInfo(id = 3, name = "Room C", seats = 12),
        RoomInfo(id = 4, name = "Focus Pod", seats = 1)
    )

    // Dates are relative to today so the sample data stays useful
    val bookings = listOf(
        Booking(roomId = 1, day = LocalDate.now(), hour = 10),
        Booking(roomId = 2, day = LocalDate.now(), hour = 10),
        Booking(roomId = 3, day = LocalDate.now().plusDays(1), hour = 14)
    )
}

/** Pretends to be a remote room booking API. */
object RoomApi {
    fun getAvailableRooms(day: LocalDate, hour: Int, people: Int): Room {
        Thread.sleep(300) // simulated network delay

        val bookedIds = RoomDatabase.bookings
            .filter { it.day == day && it.hour == hour }
            .map { it.roomId }
            .toSet()
        println("Booking $bookedIds")

        val available = RoomDatabase.rooms
            .filter { it.seats >= people && it.id !in bookedIds }
            .sortedBy { it.seats }

        println("Available rooms: $available")

        return Room(availableRooms = available)
    }
}

class GetRoomTool {

    @Tool(description = "Find rooms that are available for one hour and seat enough people.")
    fun findAvailableRooms(
        @ToolArg(description = "Date to book, as YYYY-MM-DD") day: LocalDate,
        @ToolArg(description = "Start hour, 0-23") hour: Int,
        @ToolArg(description = "Number of people who need the room", defaultValue = "1") people: Int
    ): Room {
        if (hour !in 0..23) throw ToolCallException("hour must be between 0 and 23")
        if (people < 1) throw ToolCallException("people must be at least 1")

        if (day.isBefore(LocalDate.now())) throw ToolCallException("date cannot be in the past")

        return RoomApi.getAvailableRooms(day, hour, people)
    }
}