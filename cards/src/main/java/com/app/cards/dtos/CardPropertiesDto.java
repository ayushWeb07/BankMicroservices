package com.app.cards.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "cards")
@Schema(
        name = "CardProperties",
        description = "Response containing the card properties"
)
public class CardPropertiesDto {
        @Schema(description = "Email of the support team", example = "john@doe.ai")
        private String supportEmail;

        @Schema(description = "Contact details of the support team")
        private ContactDto contact= new ContactDto();

        @Getter
        @Setter
        @Schema(
                name = "ContactDetails",
                description = "Contact details of the support team"
        )
        public static class ContactDto {
                @Schema(description = "Contact phone number of the support team", example = "121212121")
                private String phone;

                @Schema(description = "Contact within these work hours", example = "9-5")
                private String hours;

                @Schema(description = "Name of the support team", example = "john")
                private String name;
        }
}