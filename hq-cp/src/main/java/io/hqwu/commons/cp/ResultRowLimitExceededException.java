package io.hqwu.commons.cp;

import java.sql.SQLNonTransientException;

/**
 * 结果集行数超过 {@link HqcpConfig#getMaxResultRows()} 上限时抛出的异常。
 *
 * <p>配置了上限（&gt; 0）后，单个结果集第 maxResultRows+1 行到达 {@code next()} 即抛出本异常，
 * 该行不交给调用方，也不做截断。
 *
 * <p>SQLState 固定为 {@code HY000}（一般错误）：
 * <ul>
 *   <li>不用 54 / 08 / 40 类，避免 Spring {@code SQLStateSQLExceptionTranslator} 把它归成资源故障或锁失败；</li>
 *   <li>不能为 null，否则会被 hq-cp 的方言实现当成致命异常，进而关闭物理连接。</li>
 * </ul>
 *
 * @author taige (Wu, Hongqiang)
 * @since 2026-12-02
 */
public class ResultRowLimitExceededException extends SQLNonTransientException {

    private static final long serialVersionUID = 1L;

    public ResultRowLimitExceededException(String reason) {
        super(reason, "HY000");
    }
}
