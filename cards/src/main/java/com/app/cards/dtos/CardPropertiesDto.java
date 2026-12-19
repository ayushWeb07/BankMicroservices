package com.app.cards.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "cards")
@Schema(
        name = "CardProperties",
        description = "Response containing the card properties"
)
public record CardPropertiesDto(

        @Schema(description = "Email of the support team", example = "john@doe.ai")
        String supportEmail,

        @Schema(description = "Contact details of the support team")
        ContactDto contact) {

        @Schema(
                name = "ContactDetails",
                description = "Contact details of the support team"
        )
        public record ContactDto(

                @Schema(description = "Contact phone number of the support team", example = "121212121")
                String phone,

                @Schema(description = "Contact within these work hours", example = "9-5")
                String hours,

                @Schema(description = "Name of the support team", example = "john")
                String name) {}
}