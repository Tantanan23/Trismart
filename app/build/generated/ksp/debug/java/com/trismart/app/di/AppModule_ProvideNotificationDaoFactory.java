package com.trismart.app.di;

import com.trismart.app.data.repository.NotificationDao;
import com.trismart.app.data.repository.TrismartDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class AppModule_ProvideNotificationDaoFactory implements Factory<NotificationDao> {
  private final Provider<TrismartDatabase> databaseProvider;

  public AppModule_ProvideNotificationDaoFactory(Provider<TrismartDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public NotificationDao get() {
    return provideNotificationDao(databaseProvider.get());
  }

  public static AppModule_ProvideNotificationDaoFactory create(
      Provider<TrismartDatabase> databaseProvider) {
    return new AppModule_ProvideNotificationDaoFactory(databaseProvider);
  }

  public static NotificationDao provideNotificationDao(TrismartDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNotificationDao(database));
  }
}
