package resources

import io.quarkiverse.mcp.server.Resource
import io.quarkiverse.mcp.server.TextResourceContents

class SpringWorkshopResource {

    @Resource( uri = "agenda://spring-workshop", description = "Start and end time of each talk at the spring workshop."
    , mimeType = "text/markdown")
    fun SpringWorkshopAgenda(): TextResourceContents{
        return TextResourceContents.create(
            "agenda://spring-workshop",
            """
        # Spring Workshop 2027
        **Date:** April 15, 2027
        **Attendees:** 8

        | Time          | Session                          | Needs              |
        |---------------|----------------------------------|--------------------|
        | 09:00 - 09:30 | Welcome and coffee               | Seats for everyone |
        | 09:30 - 11:00 | Intro to MCP servers             | Projector          |
        | 11:00 - 11:15 | Break                            |                    |
        | 11:15 - 12:30 | Hands-on: build your first tool  | Laptops, Wi-Fi     |
        | 12:30 - 13:30 | Lunch                            |                    |
        | 13:30 - 15:00 | Resources and prompts            | Projector          |
        | 15:00 - 15:30 | Questions and wrap-up            | Whiteboard         |
        """.trimIndent()
        )
    }
}