package com.trismart.app.data.repository;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.trismart.app.data.models.Chat;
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
public final class ChatDao_Impl implements ChatDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Chat> __insertionAdapterOfChat;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<Chat> __updateAdapterOfChat;

  private final SharedSQLiteStatement __preparedStmtOfMarkChatAsRead;

  public ChatDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfChat = new EntityInsertionAdapter<Chat>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `chats` (`id`,`participantIds`,`lastMessage`,`lastMessageTime`,`unreadCount`,`isGroup`,`groupName`,`groupAvatarUrl`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Chat entity) {
        statement.bindString(1, entity.getId());
        final String _tmp = __converters.fromStringList(entity.getParticipantIds());
        statement.bindString(2, _tmp);
        statement.bindString(3, entity.getLastMessage());
        statement.bindLong(4, entity.getLastMessageTime());
        statement.bindLong(5, entity.getUnreadCount());
        final int _tmp_1 = entity.isGroup() ? 1 : 0;
        statement.bindLong(6, _tmp_1);
        if (entity.getGroupName() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getGroupName());
        }
        if (entity.getGroupAvatarUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getGroupAvatarUrl());
        }
      }
    };
    this.__updateAdapterOfChat = new EntityDeletionOrUpdateAdapter<Chat>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `chats` SET `id` = ?,`participantIds` = ?,`lastMessage` = ?,`lastMessageTime` = ?,`unreadCount` = ?,`isGroup` = ?,`groupName` = ?,`groupAvatarUrl` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Chat entity) {
        statement.bindString(1, entity.getId());
        final String _tmp = __converters.fromStringList(entity.getParticipantIds());
        statement.bindString(2, _tmp);
        statement.bindString(3, entity.getLastMessage());
        statement.bindLong(4, entity.getLastMessageTime());
        statement.bindLong(5, entity.getUnreadCount());
        final int _tmp_1 = entity.isGroup() ? 1 : 0;
        statement.bindLong(6, _tmp_1);
        if (entity.getGroupName() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getGroupName());
        }
        if (entity.getGroupAvatarUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getGroupAvatarUrl());
        }
        statement.bindString(9, entity.getId());
      }
    };
    this.__preparedStmtOfMarkChatAsRead = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE chats SET unreadCount = 0 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertChat(final Chat chat, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfChat.insert(chat);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateChat(final Chat chat, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfChat.handle(chat);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markChatAsRead(final String chatId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkChatAsRead.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, chatId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfMarkChatAsRead.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Chat>> getAllChats() {
    final String _sql = "SELECT * FROM chats ORDER BY lastMessageTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"chats"}, new Callable<List<Chat>>() {
      @Override
      @NonNull
      public List<Chat> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfParticipantIds = CursorUtil.getColumnIndexOrThrow(_cursor, "participantIds");
          final int _cursorIndexOfLastMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessage");
          final int _cursorIndexOfLastMessageTime = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageTime");
          final int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
          final int _cursorIndexOfIsGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "isGroup");
          final int _cursorIndexOfGroupName = CursorUtil.getColumnIndexOrThrow(_cursor, "groupName");
          final int _cursorIndexOfGroupAvatarUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "groupAvatarUrl");
          final List<Chat> _result = new ArrayList<Chat>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Chat _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final List<String> _tmpParticipantIds;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfParticipantIds);
            _tmpParticipantIds = __converters.toStringList(_tmp);
            final String _tmpLastMessage;
            _tmpLastMessage = _cursor.getString(_cursorIndexOfLastMessage);
            final long _tmpLastMessageTime;
            _tmpLastMessageTime = _cursor.getLong(_cursorIndexOfLastMessageTime);
            final int _tmpUnreadCount;
            _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
            final boolean _tmpIsGroup;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsGroup);
            _tmpIsGroup = _tmp_1 != 0;
            final String _tmpGroupName;
            if (_cursor.isNull(_cursorIndexOfGroupName)) {
              _tmpGroupName = null;
            } else {
              _tmpGroupName = _cursor.getString(_cursorIndexOfGroupName);
            }
            final String _tmpGroupAvatarUrl;
            if (_cursor.isNull(_cursorIndexOfGroupAvatarUrl)) {
              _tmpGroupAvatarUrl = null;
            } else {
              _tmpGroupAvatarUrl = _cursor.getString(_cursorIndexOfGroupAvatarUrl);
            }
            _item = new Chat(_tmpId,_tmpParticipantIds,_tmpLastMessage,_tmpLastMessageTime,_tmpUnreadCount,_tmpIsGroup,_tmpGroupName,_tmpGroupAvatarUrl);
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
  public Object getChatById(final String chatId, final Continuation<? super Chat> $completion) {
    final String _sql = "SELECT * FROM chats WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, chatId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Chat>() {
      @Override
      @Nullable
      public Chat call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfParticipantIds = CursorUtil.getColumnIndexOrThrow(_cursor, "participantIds");
          final int _cursorIndexOfLastMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessage");
          final int _cursorIndexOfLastMessageTime = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageTime");
          final int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
          final int _cursorIndexOfIsGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "isGroup");
          final int _cursorIndexOfGroupName = CursorUtil.getColumnIndexOrThrow(_cursor, "groupName");
          final int _cursorIndexOfGroupAvatarUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "groupAvatarUrl");
          final Chat _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final List<String> _tmpParticipantIds;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfParticipantIds);
            _tmpParticipantIds = __converters.toStringList(_tmp);
            final String _tmpLastMessage;
            _tmpLastMessage = _cursor.getString(_cursorIndexOfLastMessage);
            final long _tmpLastMessageTime;
            _tmpLastMessageTime = _cursor.getLong(_cursorIndexOfLastMessageTime);
            final int _tmpUnreadCount;
            _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
            final boolean _tmpIsGroup;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsGroup);
            _tmpIsGroup = _tmp_1 != 0;
            final String _tmpGroupName;
            if (_cursor.isNull(_cursorIndexOfGroupName)) {
              _tmpGroupName = null;
            } else {
              _tmpGroupName = _cursor.getString(_cursorIndexOfGroupName);
            }
            final String _tmpGroupAvatarUrl;
            if (_cursor.isNull(_cursorIndexOfGroupAvatarUrl)) {
              _tmpGroupAvatarUrl = null;
            } else {
              _tmpGroupAvatarUrl = _cursor.getString(_cursorIndexOfGroupAvatarUrl);
            }
            _result = new Chat(_tmpId,_tmpParticipantIds,_tmpLastMessage,_tmpLastMessageTime,_tmpUnreadCount,_tmpIsGroup,_tmpGroupName,_tmpGroupAvatarUrl);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
