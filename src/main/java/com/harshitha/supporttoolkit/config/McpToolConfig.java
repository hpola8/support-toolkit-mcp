package com.harshitha.supporttoolkit.config;

import com.harshitha.supporttoolkit.tools.CustomerSupportTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Registers CustomerSupportTools' @Tool-annotated methods with the MCP
 * server auto-configuration. This is what makes them discoverable and
 * callable by any connecting MCP client (Claude Desktop, Claude Code, etc).
 */
@Configuration
public class McpToolConfig {

    @Bean
    public ToolCallbackProvider customerSupportToolCallbacks(CustomerSupportTools customerSupportTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(customerSupportTools)
                .build();
    }
}
