package com.du.test2.mapper;

import com.du.test2.domain.Book;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BookMapper {

    @Select("select * from book order by id desc")
    List<Book> findAll();

    @Insert("insert into book(title, author, genre) values (#{title}, #{author}, #{genre})")
    void insert(Book book);

    @Select("select * from book where id = #{id}")
    Book findById(Long id);

    @Update("update book set title = #{title}, author = #{author}, genre = #{genre} where id = #{id}")
    void update(Book book);

    @Delete("delete from book where id = #{id}")
    void delete(Long id);
}
