package cn.edu.zsc.scaffold.module.common.domain;

import cn.edu.zsc.scaffold.exception.StateException;

import java.util.EnumSet;

/**
 * @author pengzheng
 */
public interface IState<T extends Enum<T>> {

    /**
     * 用于检查对象当前状态是否等于correctStatus
     *
     * @param correctState 正确状态
     */
    default void checkStatus(T correctState) {
        if (this != correctState) {
            throw new StateException(correctState.getClass(), this, correctState);
        }
    }

    /**
     * 用于检查对象当前状态是否等于correctStatus
     *
     * @param correctState 正确状态
     * @param message      抛出stateException时的异常消息
     */
    default void checkStatus(T correctState, String message) {
        if (this != correctState) {
            throw new StateException(message);
        }
    }

    /**
     * 用于检查对象当前状态是否在集合correctStates中
     *
     * @param correctStates 正确状态集合
     */
    @SuppressWarnings("SuspiciousMethodCalls")
    default void checkStatus(EnumSet<T> correctStates) {
        if (!correctStates.contains(this)) {
            throw new StateException(this.getClass(), this, correctStates);
        }
    }

    /**
     * 用于检查对象当前状态是否在集合correctStates中
     *
     * @param correctStates 正确状态集合
     * @param message       抛出stateException时的异常消息
     */
    @SuppressWarnings("SuspiciousMethodCalls")
    default void checkStatus(EnumSet<T> correctStates, String message) {
        if (!correctStates.contains(this)) {
            throw new StateException(message);
        }
    }

}
