package com.dataproviders;

import org.testng.annotations.DataProvider;

import com.utilities.ExcelUtil;

public class DataProviders {

    @DataProvider(name = "papirflyData")
    public Object[][] papirflyData()
            throws Exception {

        return ExcelUtil.getTestData(
                "Produce");
    }

    @DataProvider(name = "placeData")
    public Object[][] placeData()
            throws Exception {

        return ExcelUtil.getTestData(
                "Place");
    }
}