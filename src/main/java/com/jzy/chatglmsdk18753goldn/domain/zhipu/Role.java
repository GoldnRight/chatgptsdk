package com.jzy.chatglmsdk18753goldn.domain.zhipu;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @description 角色
 */
@Getter
@AllArgsConstructor
public enum Role {
    /**
     * user 用户输入的内容，role位user
     */
    user("user"),
    /**
     * 模型生成的内容，role位assistant
     */
    assistant("assistant"),

    /**
     * 系统
     */
    system("system"),

    ;
    private final String code;

}
