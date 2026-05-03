package com.hystu.springboot_.service;

import com.hystu.springboot_.entity.Device;
import com.hystu.springboot_.entity.User;
import com.hystu.springboot_.mapper.DeviceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    @Autowired
    private DeviceMapper deviceMapper;

    public List<Device> getDevicesByFactoryName(String factoryName) {
        return deviceMapper.findDevicesByFactoryName(factoryName);
    }

    public void addDevice(Device device) {
        deviceMapper.insertDevice(device);
    }

    public void updateDevice(Device device) {
        deviceMapper.updateDevice(device);
    }

    public void deleteDevice(Long id) {
        deviceMapper.deleteDevice(id);
    }

    public List<Device> getAllDevices() {
        List<Device> all = deviceMapper.findall();
        return all;
    }
}

