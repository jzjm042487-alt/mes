
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘焙计划',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCode',
        name: "{{momCode_52ea2250_y9kc}}",
        binding: 'momCode',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
    })
    momCode: FormControl;

    @NgFormControl({
        id: 'momEmployeeID.momEmployeeID_Name',
        name: "{{momEmployeeID_MomEmployeeID_Name_c60ba68e_7xsv}}",
        binding: 'momEmployeeID.momEmployeeID_Name',
        updateOn: 'blur',
        defaultI18nValue: '提报人',
    })
    momEmployeeID_MomEmployeeID_Name: FormControl;

    @NgFormControl({
        id: 'momTeamGroup.momTeamGroup_MomTeamName',
        name: "{{momTeamGroup_MomTeamGroup_MomTeamName_4a801bdb_ee94}}",
        binding: 'momTeamGroup.momTeamGroup_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '提报班组',
    })
    momTeamGroup_MomTeamGroup_MomTeamName: FormControl;

    @NgFormControl({
        id: 'momWareHouse.momWareHouse_MomWarehouseName',
        name: "{{momWareHouse_MomWareHouse_MomWarehouseName_950f2cb9_n1c5}}",
        binding: 'momWareHouse.momWareHouse_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWareHouse_MomWareHouse_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_04c68964_7hji}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '制单时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momTime',
        name: "{{momTime_45626960_ehnh}}",
        binding: 'momTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momTime: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_16a4c189_lww7}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '单据备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momClassesId.momClassesId_MomClassesName',
        name: "{{momClassesId_MomClassesId_MomClassesName_21eafb31_8zmm}}",
        binding: 'momClassesId.momClassesId_MomClassesName',
        updateOn: 'blur',
        defaultI18nValue: '班次名称',
    })
    momClassesId_MomClassesId_MomClassesName: FormControl;

}