package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.enums.ErrandCategory;
import com.runner.backend.enums.State;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ErrandRepository extends JpaRepository<DbErrand, Long> {

    // Rough bounding-box pre-filter -- cheap, index-friendly, done in SQL
    // so we're not pulling every POSTED errand in the country back to the
    // app just to compute Haversine distance in Java. Distance itself is
    // still computed in DbErrandService (see note there) since it needs
    // trig, not because the DB can't -- keeping the query dialect-portable
    // (no PostGIS/earthdistance extension required) matters more than
    // squeezing the sort into SQL at this scale.
    List<DbErrand> findByStatusAndPickupAddress_LatBetweenAndPickupAddress_LngBetween(
            State status, Double latMin, Double latMax, Double lngMin, Double lngMax);

    List<DbErrand> findByStatusAndCategoryAndPickupAddress_LatBetweenAndPickupAddress_LngBetween(
            State status, ErrandCategory category, Double latMin, Double latMax, Double lngMin, Double lngMax);
}
