package com.hystu.springboot_.mapper;

import com.hystu.springboot_.entity.Device;
import com.hystu.springboot_.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeviceMapper {

    @Insert("INSERT INTO devices (deviceName, deviceDescription, factoryName) VALUES (#{deviceName}, #{deviceDescription}, #{factoryName})")
    void insertDevice(Device device);

    @Update("UPDATE devices SET deviceName = #{deviceName}, deviceDescription = #{deviceDescription} WHERE id = #{id}")
    void updateDevice(Device device);

    @Delete("DELETE FROM devices WHERE id = #{id}")
    void deleteDevice(@Param("id") Long id);

    @Select("SELECT * FROM devices WHERE factoryName = #{factoryName}")
    List<Device> findDevicesByFactoryName(@Param("factoryName") String factoryName);

    @Select("SELECT * FROM devices")
    List<Device> findall();

}
