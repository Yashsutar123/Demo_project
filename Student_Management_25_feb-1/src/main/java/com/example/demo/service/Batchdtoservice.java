package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.Batchdto;
import com.example.demo.entity.Batch;

public interface Batchdtoservice {
void addbatches(Batchdto dto);
void Addallbatches(List<Batchdto> dto);
List<Batch> getallbatches();
}
