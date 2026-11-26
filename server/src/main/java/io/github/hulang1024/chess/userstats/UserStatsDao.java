package io.github.hulang1024.chess.userstats;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import io.github.hulang1024.chess.database.DaoPageParam;
import io.github.hulang1024.chess.user.SearchUserInfo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface UserStatsDao extends BaseMapper<UserStats> {
    @Select("" +
        " select" +
        "     u.*," +
        "     s.game_type as \"userStats.gameType\"," +
        "     s.play_count as \"userStats.playCount\"," +
        "     s.win_count as \"userStats.winCount\"," +
        "     s.lose_count as \"userStats.loseCount\"," +
        "     s.draw_count as \"userStats.drawCount\"" +
        " from users u" +
        " inner join user_stats s on(u.id=s.user_id)" +
        " ${ew.customSqlSegment}")
    IPage<SearchUserInfo> searchRankingUsers(DaoPageParam pageParam, @Param(Constants.WRAPPER) QueryWrapper wrapper);
}