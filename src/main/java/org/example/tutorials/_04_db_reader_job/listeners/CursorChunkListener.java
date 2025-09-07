package org.example.tutorials._04_db_reader_job.listeners;


import org.springframework.batch.core.ChunkListener;
import org.springframework.batch.core.scope.context.ChunkContext;

public class CursorChunkListener implements ChunkListener {
    @Override
    public void beforeChunk(ChunkContext chunkContext) {
        System.out.println("Chunk执行前");
    }

    @Override
    public void afterChunk(ChunkContext chunkContext) {
        System.out.println("Chunk执行后");

    }

    @Override
    public void afterChunkError(ChunkContext chunkContext) {
        System.out.println("Chunk执行有误");

    }
}
