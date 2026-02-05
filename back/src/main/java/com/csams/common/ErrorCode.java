package com.csams.common;

import lombok.Getter;

/**
 * 错误码枚举
 */
@Getter
public enum ErrorCode {

    // 通用错误码
    SUCCESS(200, "操作成功"),
    ERROR(500, "操作失败"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权,请先登录"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),

    // 用户相关
    USER_NOT_FOUND(1001, "用户不存在"),
    USER_PASSWORD_ERROR(1002, "密码错误"),
    USER_LOCKED(1003, "账户已锁定"),
    USER_PASSWORD_EXPIRED(1004, "密码已过期"),
    USER_ALREADY_EXISTS(1005, "用户已存在"),
    USER_NOT_EXIST(1006, "用户不存在"),
    PASSWORD_ERROR(1007, "密码错误"),
    USER_DISABLED(1008, "用户已被禁用"),
    TOKEN_INVALID(1009, "Token无效"),
    TOKEN_EXPIRED(1010, "Token已过期"),

    // 角色相关
    ROLE_NOT_FOUND(2001, "角色不存在"),
    ROLE_ALREADY_EXISTS(2002, "角色已存在"),

    // 部门相关
    DEPT_NOT_FOUND(3001, "部门不存在"),
    DEPT_HAS_CHILDREN(3002, "部门下存在子部门,不能删除"),
    DEPT_HAS_USERS(3003, "部门下存在用户,不能删除"),

    // 档案相关
    ARCHIVE_TYPE_NOT_FOUND(4001, "档案类型不存在"),
    ARCHIVE_NOT_FOUND(4002, "档案不存在"),
    ARCHIVE_CODE_EXISTS(4003, "档案编号已存在"),

    // 文件上传相关
    FILE_UPLOAD_ERROR(5001, "文件上传失败"),
    FILE_SIZE_EXCEED(5002, "文件大小超过限制"),
    FILE_TYPE_NOT_ALLOWED(5003, "文件类型不允许"),
    FILE_NOT_FOUND(5004, "文件不存在"),

    // 业务流程相关
    TRANSFER_ORDER_NOT_FOUND(6001, "移交单不存在"),
    BORROW_ORDER_NOT_FOUND(6002, "借阅单不存在"),

    // 四性检测相关
    FOUR_TEST_FAILED(7001, "四性检测未通过");

    private final Integer code;
    private final String msg;

    ErrorCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
