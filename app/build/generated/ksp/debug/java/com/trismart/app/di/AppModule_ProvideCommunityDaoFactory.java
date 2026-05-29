package com.trismart.app.di;

import com.trismart.app.data.repository.CommunityDao;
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
public final class AppModule_ProvideCommunityDaoFactory implements Factory<CommunityDao> {
  private final Provider<TrismartDatabase> databaseProvider;

  public AppModule_ProvideCommunityDaoFactory(Provider<TrismartDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CommunityDao get() {
    return provideCommunityDao(databaseProvider.get());
  }

  public static AppModule_ProvideCommunityDaoFactory create(
      Provider<TrismartDatabase> databaseProvider) {
    return new AppModule_ProvideCommunityDaoFactory(databaseProvider);
  }

  public static CommunityDao provideCommunityDao(TrismartDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCommunityDao(database));
  }
}
