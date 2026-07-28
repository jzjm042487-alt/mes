
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '宣传栏明细表',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'id',
        name: "{{id_554229ee_lle6}}",
        binding: 'id',
        updateOn: 'blur',
        defaultI18nValue: '主键',
    })
    id: FormControl;

    @NgFormControl({
        id: 'parentID',
        name: "{{parentID_b09707ac_lxpk}}",
        binding: 'parentID',
        updateOn: 'blur',
        defaultI18nValue: '上级对象主键',
    })
    parentID: FormControl;

    @NgFormControl({
        id: 'momDataState',
        name: "{{momDataState_e07c2851_t514}}",
        binding: 'momDataState',
        updateOn: 'change',
        defaultI18nValue: '数据状态(0:有效，1:无效)',
    })
    momDataState: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_4a93b38f_snrf}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_4a93b38f_g6g4}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_4a93b38f_ji8r}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_4a93b38f_ur9n}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdById',
        name: "{{momCreateEdit_CreatedById_4a93b38f_7rto}}",
        binding: 'momCreateEdit.createdById',
        updateOn: 'blur',
        defaultI18nValue: '创建人ID',
    })
    momCreateEdit_CreatedById: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedById',
        name: "{{momCreateEdit_LastChangedById_4a93b38f_iexy}}",
        binding: 'momCreateEdit.lastChangedById',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人ID',
    })
    momCreateEdit_LastChangedById: FormControl;

    @NgFormControl({
        id: 'momChildTitle',
        name: "{{momChildTitle_0f42c545_k9v5}}",
        binding: 'momChildTitle',
        updateOn: 'blur',
        defaultI18nValue: '子标题',
    })
    momChildTitle: FormControl;

    @NgFormControl({
        id: 'momPictureId.attachmentId',
        name: "{{momPictureId_AttachmentId_fca94be6_rtuz}}",
        binding: 'momPictureId.attachmentId',
        updateOn: 'blur',
        defaultI18nValue: '附件Id',
    })
    momPictureId_AttachmentId: FormControl;

    @NgFormControl({
        id: 'momPictureId.fileName',
        name: "{{momPictureId_FileName_fca94be6_wn5e}}",
        binding: 'momPictureId.fileName',
        updateOn: 'blur',
        defaultI18nValue: '附件名称',
    })
    momPictureId_FileName: FormControl;

    @NgFormControl({
        id: 'momPictureId.fileSize',
        name: "{{momPictureId_FileSize_fca94be6_77yu}}",
        binding: 'momPictureId.fileSize',
        updateOn: 'blur',
        defaultI18nValue: '附件大小',
    })
    momPictureId_FileSize: FormControl;

    @NgFormControl({
        id: 'momPictureId.fileCreateTime',
        name: "{{momPictureId_FileCreateTime_fca94be6_r79a}}",
        binding: 'momPictureId.fileCreateTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '附件上传时间',
    })
    momPictureId_FileCreateTime: FormControl;

    @NgFormControl({
        id: 'momLinkInformation',
        name: "{{momLinkInformation_c189c197_1nj5}}",
        binding: 'momLinkInformation',
        updateOn: 'blur',
        defaultI18nValue: '链接信息',
    })
    momLinkInformation: FormControl;

}