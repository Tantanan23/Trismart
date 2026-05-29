package com.trismart.app.data.repository;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.trismart.app.data.models.CommunityPost;
import com.trismart.app.data.models.PostType;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CommunityDao_Impl implements CommunityDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CommunityPost> __insertionAdapterOfCommunityPost;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<CommunityPost> __deletionAdapterOfCommunityPost;

  public CommunityDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCommunityPost = new EntityInsertionAdapter<CommunityPost>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `community_posts` (`id`,`authorId`,`authorName`,`barangay`,`content`,`imageUrl`,`postType`,`timestamp`,`likesCount`,`commentsCount`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CommunityPost entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getAuthorId());
        statement.bindString(3, entity.getAuthorName());
        statement.bindString(4, entity.getBarangay());
        statement.bindString(5, entity.getContent());
        if (entity.getImageUrl() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getImageUrl());
        }
        final String _tmp = __converters.fromPostType(entity.getPostType());
        statement.bindString(7, _tmp);
        statement.bindLong(8, entity.getTimestamp());
        statement.bindLong(9, entity.getLikesCount());
        statement.bindLong(10, entity.getCommentsCount());
      }
    };
    this.__deletionAdapterOfCommunityPost = new EntityDeletionOrUpdateAdapter<CommunityPost>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `community_posts` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CommunityPost entity) {
        statement.bindString(1, entity.getId());
      }
    };
  }

  @Override
  public Object insertPost(final CommunityPost post, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCommunityPost.insert(post);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deletePost(final CommunityPost post, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCommunityPost.handle(post);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CommunityPost>> getPostsByBarangay(final String barangay) {
    final String _sql = "SELECT * FROM community_posts WHERE barangay = ? ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, barangay);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"community_posts"}, new Callable<List<CommunityPost>>() {
      @Override
      @NonNull
      public List<CommunityPost> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAuthorId = CursorUtil.getColumnIndexOrThrow(_cursor, "authorId");
          final int _cursorIndexOfAuthorName = CursorUtil.getColumnIndexOrThrow(_cursor, "authorName");
          final int _cursorIndexOfBarangay = CursorUtil.getColumnIndexOrThrow(_cursor, "barangay");
          final int _cursorIndexOfContent = CursorUtil.getColumnIndexOrThrow(_cursor, "content");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfPostType = CursorUtil.getColumnIndexOrThrow(_cursor, "postType");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLikesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "likesCount");
          final int _cursorIndexOfCommentsCount = CursorUtil.getColumnIndexOrThrow(_cursor, "commentsCount");
          final List<CommunityPost> _result = new ArrayList<CommunityPost>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CommunityPost _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpAuthorId;
            _tmpAuthorId = _cursor.getString(_cursorIndexOfAuthorId);
            final String _tmpAuthorName;
            _tmpAuthorName = _cursor.getString(_cursorIndexOfAuthorName);
            final String _tmpBarangay;
            _tmpBarangay = _cursor.getString(_cursorIndexOfBarangay);
            final String _tmpContent;
            _tmpContent = _cursor.getString(_cursorIndexOfContent);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final PostType _tmpPostType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfPostType);
            _tmpPostType = __converters.toPostType(_tmp);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpLikesCount;
            _tmpLikesCount = _cursor.getInt(_cursorIndexOfLikesCount);
            final int _tmpCommentsCount;
            _tmpCommentsCount = _cursor.getInt(_cursorIndexOfCommentsCount);
            _item = new CommunityPost(_tmpId,_tmpAuthorId,_tmpAuthorName,_tmpBarangay,_tmpContent,_tmpImageUrl,_tmpPostType,_tmpTimestamp,_tmpLikesCount,_tmpCommentsCount);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<CommunityPost>> getAllPosts() {
    final String _sql = "SELECT * FROM community_posts ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"community_posts"}, new Callable<List<CommunityPost>>() {
      @Override
      @NonNull
      public List<CommunityPost> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAuthorId = CursorUtil.getColumnIndexOrThrow(_cursor, "authorId");
          final int _cursorIndexOfAuthorName = CursorUtil.getColumnIndexOrThrow(_cursor, "authorName");
          final int _cursorIndexOfBarangay = CursorUtil.getColumnIndexOrThrow(_cursor, "barangay");
          final int _cursorIndexOfContent = CursorUtil.getColumnIndexOrThrow(_cursor, "content");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfPostType = CursorUtil.getColumnIndexOrThrow(_cursor, "postType");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfLikesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "likesCount");
          final int _cursorIndexOfCommentsCount = CursorUtil.getColumnIndexOrThrow(_cursor, "commentsCount");
          final List<CommunityPost> _result = new ArrayList<CommunityPost>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CommunityPost _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpAuthorId;
            _tmpAuthorId = _cursor.getString(_cursorIndexOfAuthorId);
            final String _tmpAuthorName;
            _tmpAuthorName = _cursor.getString(_cursorIndexOfAuthorName);
            final String _tmpBarangay;
            _tmpBarangay = _cursor.getString(_cursorIndexOfBarangay);
            final String _tmpContent;
            _tmpContent = _cursor.getString(_cursorIndexOfContent);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final PostType _tmpPostType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfPostType);
            _tmpPostType = __converters.toPostType(_tmp);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpLikesCount;
            _tmpLikesCount = _cursor.getInt(_cursorIndexOfLikesCount);
            final int _tmpCommentsCount;
            _tmpCommentsCount = _cursor.getInt(_cursorIndexOfCommentsCount);
            _item = new CommunityPost(_tmpId,_tmpAuthorId,_tmpAuthorName,_tmpBarangay,_tmpContent,_tmpImageUrl,_tmpPostType,_tmpTimestamp,_tmpLikesCount,_tmpCommentsCount);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
