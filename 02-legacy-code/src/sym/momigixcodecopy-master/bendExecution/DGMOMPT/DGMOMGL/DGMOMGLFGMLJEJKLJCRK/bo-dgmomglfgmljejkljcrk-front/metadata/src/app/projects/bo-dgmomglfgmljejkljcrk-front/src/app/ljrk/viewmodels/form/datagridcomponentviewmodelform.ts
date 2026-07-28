
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件出入库',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCode',
        name: "{{momCode_538b7729_h7bu}}",
        binding: 'momCode',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
    })
    momCode: FormControl;

    @NgFormControl({
        id: 'momManufacturers',
        name: "{{momManufacturers_1cd68707_dmz1}}",
        binding: 'momManufacturers',
        updateOn: 'blur',
        defaultI18nValue: '厂商',
    })
    momManufacturers: FormControl;

    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_b0407ec2_8c4n}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momDocumentType',
        name: "{{momDocumentType_8ca169fa_f64a}}",
        binding: 'momDocumentType',
        updateOn: 'change',
        defaultI18nValue: '单据类型',
    })
    momDocumentType: FormControl;

    @NgFormControl({
        id: 'momDocumentTime',
        name: "{{momDocumentTime_03539172_2dr2}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momDocumentState',
        name: "{{momDocumentState_0c3a1afa_z2ik}}",
        binding: 'momDocumentState',
        updateOn: 'change',
        defaultI18nValue: '单据状态',
    })
    momDocumentState: FormControl;

}