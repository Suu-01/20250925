package com.du.test2.mapper;

import com.du.test2.domain.Comment;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CommentMapper {

    @Select("select * from comment where book_id = #{bookId} order by created_at asc")
    List<Comment> findByBookId(Long bookId);

    @Insert("insert into comment(book_id, writer, content) values (#{bookId}, #{writer}, #{content})")
    void insert(Comment comment);

    @Delete("delete from comment where id = #{id}")
    void delete(Long id);
}
