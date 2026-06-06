package com.codekage.arcvaultx.controller;

import com.codekage.arcvaultx.DTO.FolderResponse;
import com.codekage.arcvaultx.DTO.PaginatedResponse;
import com.codekage.arcvaultx.service.FolderService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/folders")
@RequiredArgsConstructor
public class FolderController {
    private final FolderService folderService;

    @Operation(summary = "Create Folder")
    @PostMapping
    public ResponseEntity<String> uploadFolders(@Valid @RequestBody FolderResponse request)throws  Exception{
        folderService.uploadFolder(request.getFolderName(),request.getParentFolderId());
        return ResponseEntity.ok("Folder Created");
    }

    @Operation(summary = "Create Folder")
    @GetMapping("/{parentFolderId}/contents")
    public ResponseEntity<Map<String, Object>> browseFolder(@PathVariable Long parentFolderId,
                                                            @RequestParam(defaultValue = "10") int size,
                                                            @RequestParam(defaultValue = "0") int pageNum)throws Exception{
        Map<String, Object> folderResponse = folderService.getFolderContents(parentFolderId, size, pageNum);
        return ResponseEntity.ok(folderResponse);
    }

    @Operation(summary = "Get Root Folders")
    @GetMapping
    public ResponseEntity<PaginatedResponse<FolderResponse>>  getParentFolders(@RequestParam(defaultValue = "0")int pageNum,
                                                                               @RequestParam(defaultValue = "10") int size) throws Exception{
        PaginatedResponse<FolderResponse> parentFolderList = folderService.getParentFolders(size, pageNum);
        return ResponseEntity.ok(parentFolderList);
    }
}
