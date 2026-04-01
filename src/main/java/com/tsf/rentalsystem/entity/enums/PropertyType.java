package com.tsf.rentalsystem.entity.enums;

public enum PropertyType {

    // Residential (long-term rentals)
    HOUSE,
    VILLA,
    APARTMENT,
    STUDIO,
    PENTHOUSE,

    // Shared Living (high-demand rental segment)
    PG,
    HOSTEL,

    // Commercial (lease-heavy)
    OFFICE,
    SHOP,
    SHOWROOM,
    CO_WORKING,

    // Industrial (mostly lease)
    WAREHOUSE,
    FACTORY,
    INDUSTRIAL_SHED,

    // Hospitality (short-term rent)
    HOTEL,
    RESORT,

    OTHER
}