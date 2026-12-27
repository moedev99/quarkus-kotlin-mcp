package prompts

import io.quarkiverse.mcp.server.Prompt
import io.quarkiverse.mcp.server.PromptArg
import io.quarkiverse.mcp.server.PromptMessage
import io.quarkiverse.mcp.server.TextContent

class BookMeeting {

    @Prompt(name = "find_team_room", description = "Find a room for a team meeting")
    fun findTeamRoom(
        @PromptArg(description = "Date as YYYY-MM-DD, e.g. 2027-03-01") day: String,
        @PromptArg(description = "Start hour, 0-23") hour: String,
        @PromptArg(description = "Number of people") people: String
    ): PromptMessage =
        PromptMessage.withUserRole(
            TextContent(
                """
            I need a meeting room on $day at $hour:00 for $people people.
            1. Check availability with the findAvailableRooms tool.
            2. Recommend the smallest room that fits.
            3. Read the rooms://policy resource and tell me if any rule applies.
            """.trimIndent()
            )
        )

}