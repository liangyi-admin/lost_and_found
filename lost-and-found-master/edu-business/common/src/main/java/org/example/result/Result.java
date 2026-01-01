package org.example.result;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * @author wusen
 * @date 2021/1/12
 */
public class Result<T> implements Serializable {
    /**
     * 响应代码
     */
    @ApiModelProperty("响应代码")
    private String code;

    /**
     * 提示信息
     */
    @ApiModelProperty("提示信息")
    private String msg;

    /**
     * 具体的内容
     */
    @ApiModelProperty("具体的内容")
    private T data;

    /**
     * 成功时候的调用
     * @param <T>
     * @return
     */
    public static <T> Result<T> success(T data){
        return new Result<>(data);
    }

    /**
     * 根据返回的状态对象， 构建返回结果
     * @param resultEnum
     * @param <T>
     * @return
     */
//    public static <T> Result<T> build(ResultEnum resultEnum) {
//        return new Result<>(resultEnum);
//    }

    /**
     * 根据 code， 和  msg 构建返回结果
     * @param code
     * @param msg
     * @param <T>
     * @return
     */
    public static <T> Result<T> build(String code, String msg) {
        return new Result<T>(code, msg);
    }

    /**
     * 根据 code， 和  msg, 和 data 构建返回结果
     * @param code
     * @param msg
     * @param <T>
     * @return
     */
    public static <T> Result<T> build(String code, String msg, T data) {
        return new Result<T>(code, msg, data);
    }

    /**
     * 失败的调用
     * @param codeMsg
     * @param <T>
     * @return
     */
    public static <T> Result<T> error(String codeMsg) {
        return new Result<>(codeMsg);
    }

    private Result(T data) {
        this.code = ResultEnum.SUCCESS.getCode();
        this.msg = ResultEnum.SUCCESS.getMsg();
        this.data = data;
    }

    /**
     * 用户未登陆
     * @param msg
     * @param <T>
     * @return
     */
    public static <T> Result<T> notLogin(String msg) {
        return new Result<>(ResultEnum.NOT_LOGIN.getCode(), msg);
    }

    /**
     * 用户已在其他地方登录
     * @param msg
     * @param <T>
     * @return
     */
    public static <T> Result<T> otherPlaceLogin(String msg) {
        return new Result<>(ResultEnum.OTHERPLACE_LOGIN.getCode(), msg);
    }


    /**
     * 失败的调用 将返回结果传入
     * @param data
     * @param <T>
     * @return
     */
    public static <T> Result<T> error(T data) {
        return new Result<>(ResultEnum.ERROR.getCode(), ResultEnum.ERROR.getMsg(), data);
    }

    private Result(String msg) {
        this.code = ResultEnum.ERROR.getCode();
        this.data = null;
        this.msg = msg;
    }

    private Result(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private Result(String code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
