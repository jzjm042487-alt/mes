
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '排产基础数据维护',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_62f5b757_trtp}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_62f5b757_jlrp}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_62f5b757_st38}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_62f5b757_2j61}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momPartType.momPartType_MomPartType',
        name: "{{momPartType_MomPartType_MomPartType_60f65778_bskc}}",
        binding: 'momPartType.momPartType_MomPartType',
        updateOn: 'blur',
        defaultI18nValue: '部件类型',
    })
    momPartType_MomPartType_MomPartType: FormControl;

    @NgFormControl({
        id: 'momProcessName',
        name: "{{momProcessName_0c6445fc_l5fi}}",
        binding: 'momProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    momProcessName: FormControl;

    @NgFormControl({
        id: 'momProductTime',
        name: "{{momProductTime_fbef5d6d_vyxv}}",
        binding: 'momProductTime',
        updateOn: 'blur',
        defaultI18nValue: '生产时间',
    })
    momProductTime: FormControl;

    @NgFormControl({
        id: 'momStartProcess.momStartProcess_MomProcessName',
        name: "{{momStartProcess_MomStartProcess_MomProcessName_75a08f56_lxa6}}",
        binding: 'momStartProcess.momStartProcess_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    momStartProcess_MomStartProcess_MomProcessName: FormControl;

    @NgFormControl({
        id: 'momEndProcess.momEndProcess_MomProcessName',
        name: "{{momEndProcess_MomEndProcess_MomProcessName_70b12c8f_4z61}}",
        binding: 'momEndProcess.momEndProcess_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    momEndProcess_MomEndProcess_MomProcessName: FormControl;

    @NgFormControl({
        id: 'momWorkShopId.momWorkShopId_MomFactoryName',
        name: "{{momWorkShopId_MomWorkShopId_MomFactoryName_dff1b308_8c3u}}",
        binding: 'momWorkShopId.momWorkShopId_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    momWorkShopId_MomWorkShopId_MomFactoryName: FormControl;

}