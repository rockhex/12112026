package ar.edu.dai.robotmonitor.data

import ar.edu.dai.robotmonitor.data.local.RobotEntity
import ar.edu.dai.robotmonitor.domain.model.Robot
import ar.edu.dai.robotmonitor.domain.model.RobotStatus
import ar.edu.dai.robotmonitor.remote.RobotDto

fun RobotDto.toEntity() = RobotEntity(id, name, sector, battery, status, updatedAt)

fun RobotEntity.toDomain() = Robot(id, name, sector, battery, RobotStatus.fromRaw(status), updatedAt)
